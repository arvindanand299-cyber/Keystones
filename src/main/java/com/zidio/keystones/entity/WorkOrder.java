package com.zidio.keystones.entity;

import java.time.LocalDateTime;

import com.zidio.keystones.enums.Priority;
import com.zidio.keystones.enums.WorkStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="work_order")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkOrder {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@Column(nullable=false)
	private String title;
	@Column(length=5000)
	private String description;
	@Enumerated(EnumType.STRING)
	private Priority priority;

	@Enumerated(EnumType.STRING)
	private WorkStatus workstatus;

	@Column(name="custmer_Id",nullable=false)
	private Long customerId;

	@Column(name="site_id",nullable=false)
	private Long siteId;

	@Column(name="technician_id",nullable=false)
	private Long technicianId;

	private LocalDateTime createAt;
	private LocalDateTime slaDueDate;
	private LocalDateTime updateedAt;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Priority getPriority() {
		return priority;
	}
	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	public WorkStatus getWorkstatus() {
		return workstatus;
	}
	public void setWorkstatus(WorkStatus workstatus) {
		this.workstatus = workstatus;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public Long getSiteId() {
		return siteId;
	}
	public void setSiteId(Long siteId) {
		this.siteId = siteId;
	}
	public Long getTechnicianId() {
		return technicianId;
	}
	public void setTechnicianId(Long technicianId) {
		this.technicianId = technicianId;
	}
	public LocalDateTime getCreateAt() {
		return createAt;
	}
	public void setCreateAt(LocalDateTime createAt) {
		this.createAt = createAt;
	}
	public LocalDateTime getSlaDueDate() {
		return slaDueDate;
	}
	public void setSlaDueDate(LocalDateTime slaDueDate) {
		this.slaDueDate = slaDueDate;
	}
	public LocalDateTime getUpdateedAt() {
		return updateedAt;
	}
	public void setUpdateedAt(LocalDateTime updateedAt) {
		this.updateedAt = updateedAt;
	}




}
