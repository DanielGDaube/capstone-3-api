package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }

    public Profile getById(int id){
        return profileRepository.findById(id).orElse(null);
    }

    public Profile update(int id, Profile profile){

        Profile existing = profileRepository.findById(id).orElseThrow();
        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setAddress(profile.getAddress());
        existing.setState(profile.getState());
        existing.setCity(profile.getCity());
        existing.setZip(profile.getZip());
        existing.setEmail(profile.getEmail());
        existing.setPhone(profile.getPhone());
        return profileRepository.save(existing);
    }
}
