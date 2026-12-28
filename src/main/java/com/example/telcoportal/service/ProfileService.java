package com.example.telcoportal.service;

import com.example.telcoportal.entity.data.*;
import com.example.telcoportal.entity.request.*;
import com.example.telcoportal.entity.response.*;
import com.example.telcoportal.exception.PortalException;
import com.example.telcoportal.repository.PortalRepository;
import java.util.*;
import static com.example.telcoportal.entity.data.ErrorCode.*;
import org.springframework.stereotype.Service;
@Service
public class ProfileService {
    private final PortalRepository store;
    public ProfileService(PortalRepository store) { this.store=store; }
    public ProfileDto profile() { synchronized(store) { return store.profile; } }
    public ProfileDto update(ProfileRequest dto) {
        synchronized(store) {
            ProfileDto p=store.profile;
            String name=dto.name()==null?p.name():dto.name().trim();
            String email=dto.email()==null?p.email():dto.email().trim();
            if(name.length()<3 || !email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) throw new PortalException(DATA_TIDAK_VALID);
            store.profile=new ProfileDto(name,email,p.msisdn(),p.nikMasked(),p.nikVerified());
            return store.profile;
        }
    }
    public ProfileDto identity(IdentityRequest dto) {
        if(dto.nik()==null || !dto.nik().matches("[0-9]{16}")) throw new PortalException(DATA_TIDAK_VALID);
        synchronized(store) {
            ProfileDto p=store.profile;
            String mask=dto.nik().substring(0,2)+"•".repeat(10)+dto.nik().substring(12);
            return store.profile=new ProfileDto(p.name(),p.email(),p.msisdn(),mask,true);
        }
    }
    public FamilyDto family() { synchronized(store) { return store.family; } }
    public FamilyDto add(FamilyRequest dto) {
        if(dto.name()==null || dto.name().trim().length()<3 || dto.msisdn()==null || !dto.msisdn().matches("08[0-9]{8,12}") || dto.allocationGb()==null || dto.allocationGb()<0) throw new PortalException(DATA_TIDAK_VALID);
        synchronized(store) {
            FamilyDto f=store.family;
            if(f.members().stream().anyMatch(m -> m.msisdn().equals(dto.msisdn()))) throw new PortalException(ANGGOTA_DUPLIKAT);
            if((long)f.members().stream().mapToInt(FamilyMember::allocationGb).sum()+dto.allocationGb()>f.totalGb()) throw new PortalException(ALOKASI_TIDAK_VALID);
            List<FamilyMember> members=new ArrayList<>(f.members());
            members.add(new FamilyMember("fam-"+(members.size()+1),dto.name().trim(),"Anggota",dto.msisdn(),dto.allocationGb(),0));
            return store.family=new FamilyDto(f.totalGb(),List.copyOf(members));
        }
    }
    public FamilyDto allocations(List<AllocationRequest> changes) {
        if(changes==null || changes.isEmpty()) throw new PortalException(DATA_TIDAK_VALID);
        synchronized(store) {
            FamilyDto f=store.family;
            Map<String,Integer> planned=new HashMap<>();
            for(AllocationRequest a:changes) {
                if(a==null || a.id()==null || a.allocationGb()==null) throw new PortalException(DATA_TIDAK_VALID);
                FamilyMember member=f.members().stream().filter(m->m.id().equals(a.id())).findFirst().orElseThrow(()->new PortalException(ANGGOTA_TIDAK_DITEMUKAN));
                if(a.allocationGb()<member.usedGb() || planned.putIfAbsent(a.id(),a.allocationGb())!=null) throw new PortalException(ALOKASI_TIDAK_VALID);
            }
            List<FamilyMember> members=f.members().stream().map(m -> new FamilyMember(m.id(),m.name(),m.role(),m.msisdn(),planned.getOrDefault(m.id(),m.allocationGb()),m.usedGb())).toList();
            if(members.stream().mapToLong(FamilyMember::allocationGb).sum()>f.totalGb()) throw new PortalException(ALOKASI_TIDAK_VALID);
            return store.family=new FamilyDto(f.totalGb(),members);
        }
    }
}
