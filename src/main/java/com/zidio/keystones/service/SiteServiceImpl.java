package com.zidio.keystones.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio.keystones.dto.SiteDTO;
import com.zidio.keystones.entity.Customer;
import com.zidio.keystones.entity.Site;
import com.zidio.keystones.repository.CustomerRepository;
import com.zidio.keystones.repository.SiteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SiteServiceImpl implements SiteService {

	@Autowired
	private SiteRepository siteRepo;
	@Autowired
	private CustomerRepository customerRepo;


	public SiteDTO createSite(SiteDTO site) {

		Customer customer = customerRepo.findById(site.getCustomerId())
				.orElseThrow(()->new RuntimeException("Customer not found"));

		Site sites = new Site();
		sites.setStateName(site.getSiteName());
		sites.setBuildingName(site.getBuildingName());
		sites.setBuildingNo(site.getBuildingNo());
		sites.setRoomNo(site.getRoomNo());
		sites.setFloorNo(site.getFloorNo());
		sites.setLanNo(site.getLanNo());
		sites.setCityName(site.getCityName());
		sites.setStateName(site.getStateName());
		sites.setCountryName(site.getCountryName());
		sites.setZipCode(site.getZipCode());
		sites.setLandMark(site.getLandMark());
		sites.setCustomer(customer);
		siteRepo.save(sites);

		return mapToDTO(sites);

	}
	public SiteDTO updateSite(Long id,SiteDTO dtos) {
		Site site = siteRepo.findById(id)
				.orElseThrow(()->new RuntimeException("Site not found"));
		site.setSiteName(dtos.getSiteName());
		site.setCityName(dtos.getCityName());
		site.setStateName(dtos.getStateName());
		site.setCountryName(dtos.getCountryName());
		site.setZipCode(dtos.getZipCode());

		siteRepo.save(site);

		return mapToDTO(site);
	}

	public SiteDTO getSite(Long id) {
		Site site = siteRepo.findById(id)
				.orElseThrow(()-> new RuntimeException("Site not found"));

		return mapToDTO(site);
	}

	public List<SiteDTO>getAllSite(Long customerId){
		return siteRepo.findByCustomerId(customerId)
				.stream()
				.map(this::mapToDTO)
				.collect(Collectors.toList());

	}

	public void deleteSite(Long id) {
		siteRepo.deleteById(id);
	}
private SiteDTO mapToDTO(Site site) {

	SiteDTO dto = new SiteDTO();
	dto.setBuildingName(site.getBuildingName());
	dto.setBuildingNo(site.getBuildingNo());
	dto.setFloorNo(site.getFloorNo());
	dto.setRoomNo(site.getRoomNo());
	dto.setLandMark(site.getLandMark());
	dto.setSiteName(site.getSiteName());
	dto.setCityName(site.getCityName());
	dto.setCountryName(site.getCountryName());
	dto.setZipCode(site.getZipCode());
	dto.setCustomerId(site.getCustomer().getId());

	return dto;

}

}
