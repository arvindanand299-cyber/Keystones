package com.zidio.keystones.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.zidio.keystones.entity.Technician;
import com.zidio.keystones.repository.TechnicianRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TechnicianServiceImpl implements TechnicianService {


	private final TechnicianRepository technicianRepo;
	@Transactional

	public Technician createTechnician(Technician technician) {

		if(technicianRepo.existsByEmpCode(technician.getEmpCode())) {
			throw new RuntimeException("Employee code already exist");
		}
		if(technicianRepo.existsByEmail(technician.getEmail())) {
			throw new RuntimeException("Employee email already exist");
		}
		technician.setId(null);
		technician.setActive(true);


		return technicianRepo.save(technician);
	}
	@Transactional(readOnly=true)
	public Technician getTechnician(Long id) {
		return technicianRepo.findById(id).orElseThrow(()->new RuntimeException("Technician not found:"+id));
	}
	@Transactional(readOnly=true)
	public List<Technician>getAllTechnician(){
		return technicianRepo.findAll();
	}
	@Transactional
	public Technician updateTechnician(Long id,Technician technicians) {
		Technician existing = getTechnician(id);

//		if(!existing.getEmail().equalsIgnoreCase(technicians.getEmail() && technicianRepo.existByEmail(technicians.getEmail()))) {
//			throw new RuntimeException("Email already exist");
//		}

		existing.setName(technicians.getName());
		existing.setEmail(technicians.getEmail());
		existing.setPhone(technicians.getPhone());
		existing.setSpecialization(technicians.getSpecialization());
		existing.setAvialable(technicians.getAvialable());
		existing.setCity(technicians.getCity());
		existing.setState(technicians.getState());
		existing.setZipCode(technicians.getZipCode());


		 return technicianRepo.save(existing);

	    }
	public void deleteTechnician(Long id) {

		Technician technician = getTechnician(id);
		technician.setActive(false);
		technicianRepo.save(technician);
	}

}
