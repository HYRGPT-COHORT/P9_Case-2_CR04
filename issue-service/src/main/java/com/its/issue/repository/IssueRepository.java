package com.its.issue.repository;

import java.util.List;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.its.issue.entity.Issue;
 
public interface IssueRepository extends JpaRepository<Issue,Integer> {
 
	List<Issue> findAllByProjectId(int projectId);
 
	List<Issue> findAllByAssigneeId(int asigneeId);

	List<Issue> findByProjectOwnerId(int ownerId);
 
}