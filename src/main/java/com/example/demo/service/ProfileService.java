package com.example.demo.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.ProfileDTO;
import com.example.demo.entity.Developer;
import com.example.demo.entity.Education;
import com.example.demo.entity.Experience;
import com.example.demo.entity.Profile;
import com.example.demo.entity.Strength;
import com.example.demo.repository.ProfileRepository;

@Service
public class ProfileService {
    @Value("${upload.path}")
    private String uploadDir;


    @Autowired
    private ProfileRepository profileRepository;

    public Profile saveStudent(ProfileDTO profileDTO, @RequestParam("file") MultipartFile file) throws IOException {
    	 
    	   

             // Ensure directory exists
             Path uploadPath = Paths.get(uploadDir);
             
             if (!Files.exists(uploadPath)) {
                 Files.createDirectories(uploadPath);
             }

             // Save file with UUID to prevent name conflicts
             String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
             Path filePath = uploadPath.resolve(fileName);
             Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
             
    	
    	Profile profile = new Profile();
    	profile.setName(profileDTO.getName());   	
        profile.setPhone(profileDTO.getPhone());
    	profile.setEmail(profileDTO.getEmail());
    	profile.setDob(profileDTO.getDob());
    	profile.setDom(profileDTO.getDom());
    	profile.setNoticePeriod(profileDTO.getNoticePeriod());
    	//profile.setDev_type(profileDTO.getDev_type());    
    	profile.setFilename(fileName);
    	profile.setFilepath(filePath.toString());
    	
    	
    	//profile.setExperience(studentDTO.getExperience());

        List<Education> educationList = profileDTO.getEducation().stream().map(eduDTO -> {
           
        	Education edu = new Education();
            edu.setQualification(eduDTO.getQualification());
            edu.setSpecialization(eduDTO.getSpecialization());
            edu.setUniversity(eduDTO.getUniversity());
            edu.setState(eduDTO.getState());
            edu.setCity(eduDTO.getCity());
            edu.setMode(eduDTO.getMode());
            edu.setPercentage(eduDTO.getPercentage());
            edu.setStartDate(eduDTO.getStartDate());
            edu.setEndDate(eduDTO.getEndDate());
            
            return edu;
            
        }).collect(Collectors.toList());
        
        recalculateEducationGaps(educationList);
        
        
        List<Experience> experienceList = profileDTO.getExperience().stream().map(expDTO -> {
        	
        	Experience exp = new Experience();
        	exp.setCompanyname(expDTO.getCompanyname());
        	exp.setDesignation(expDTO.getDesignation());
        	exp.setAddress(expDTO.getAddress());
        	exp.setStartDate(expDTO.getStartDate());
			exp.setEndDate(expDTO.getEndDate());
			exp.setTechnologies(expDTO.getTechnologies());			        	
        	exp.setSalary(expDTO.getSalary());        	
            return exp;
            
        }).collect(Collectors.toList());

        recalculateExperienceGaps(experienceList);
        
        List<Strength> strengthList = profileDTO.getStrength().stream().map(strDTO -> {
        	
        	Strength str = new Strength();
        	str.setTechnology(strDTO.getTechnology());
        	str.setSgrade(strDTO.getSgrade());     
        	return str;
        	
        }).collect(Collectors.toList());  
        
        
     // ========== DEVELOPER EXPERIENCE ==========
        
        
        List<Developer> developerExperience = profileDTO.getDeveloperExperience().stream().map(strDTO1 -> {
        	
        	Developer str = new Developer();
        	str.setType(strDTO1.getType());
        	str.setYears(strDTO1.getYears());     
        	return str;
        	
        }).collect(Collectors.toList());  
        
        //ak_786@456
//        List<DeveloperExperience> developerExperienceList =
//        	    Optional.ofNullable(profileDTO.getDeveloperExperience())
//        	        .orElse(new ArrayList<>())
//        	        .stream()
//        	        .map(deDTO -> {
//        	            DeveloperExperience de = new DeveloperExperience();
//        	            de.setType(deDTO.getType());
//        	            de.setYears(deDTO.getYears());
//        	            return de;
//        	        })
//        	        .collect(Collectors.toList());

        	//profile.setDeveloperExperience(developerExperienceList);


      
        profile.setEducation(educationList);        
        profile.setExperience(experienceList);
        profile.setStrength(strengthList);
        profile.setDeveloper(developerExperience);
       
        return profileRepository.save(profile);
    }
    
    public void deleteProfile(Long id) {
    	profileRepository.deleteById(id);
    }
    
    public Profile getUserById(Long id) {
        return profileRepository.findById(id).orElse(null);
    }
    
    private void recalculateEducationGaps(List<Education> educationList) {
    	
    	educationList.sort(
    		    Comparator.comparing(Education::getStartDate, Comparator.nullsLast(Comparator.naturalOrder()))
    		);

        for (int i = 0; i < educationList.size(); i++) {
        	
            Education current = educationList.get(i);

            if (i == 0) {
                current.setGapDuration(null);
            } else {
                Education previous = educationList.get(i - 1);
                LocalDate prevEnd = previous.getEndDate();
                LocalDate currStart = current.getStartDate();

                if (prevEnd != null && currStart != null && currStart.isAfter(prevEnd)) {
                    LocalDate gapStart = prevEnd.plusDays(1);
                    LocalDate gapEnd = currStart.minusDays(1);

                    if (gapEnd.isAfter(gapStart)) {
                        Period gap = Period.between(gapStart, gapEnd);
                        current.setGapDuration(formatPeriod(gap));
                    } else {
                        current.setGapDuration("0 days");
                    }
                } else {
                    current.setGapDuration("0 days");
                }
            }
        }
    }

 
 private void recalculateExperienceGaps(List<Experience> experienceList) {
    	
	 experienceList.sort(
			    Comparator.comparing(Experience::getStartDate, Comparator.nullsLast(Comparator.naturalOrder()))
			);

        for (int i = 0; i < experienceList.size(); i++) {
        	
        	Experience current = experienceList.get(i);

            if (i == 0) {
                current.setGapDuration(null);
            } else {
            	Experience previous = experienceList.get(i - 1);
                LocalDate prevEnd = previous.getEndDate();
                LocalDate currStart = current.getStartDate();

                if (prevEnd != null && currStart != null && currStart.isAfter(prevEnd)) {
                    LocalDate gapStart = prevEnd.plusDays(1);
                    LocalDate gapEnd = currStart.minusDays(1);

                    if (gapEnd.isAfter(gapStart)) {
                        Period gap = Period.between(gapStart, gapEnd);
                        current.setGapDuration(formatPeriod(gap));
                    } else {
                        current.setGapDuration("0 days");
                    }
                } else {
                    current.setGapDuration("0 days");
                }
            }
        }
    }

    private String formatPeriod(Period period) {
        StringBuilder sb = new StringBuilder();
        if (period.getYears() > 0) sb.append(period.getYears()).append(" year").append(period.getYears() > 1 ? "s " : " ");
        if (period.getMonths() > 0) sb.append(period.getMonths()).append(" month").append(period.getMonths() > 1 ? "s " : " ");
        if (period.getDays() > 0) sb.append(period.getDays()).append(" day").append(period.getDays() > 1 ? "s" : "");
        String formatted = sb.toString().trim();
        return formatted.isEmpty() ? "0 days" : formatted;
    }  
    
    
}

