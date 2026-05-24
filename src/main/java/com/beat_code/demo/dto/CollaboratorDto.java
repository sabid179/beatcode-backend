package com.beat_code.demo.dto;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;

public class CollaboratorDto {
    private ResourceType resourceType;
    private Integer problemId;
    private Integer contestId;
    private Integer collaboratorId;
    private CollaboratorStatus status;

    public CollaboratorDto(ResourceType resourceType, Integer problemId, Integer contestId, Integer collaboratorId, CollaboratorStatus status) {
        this.resourceType = resourceType;
        this.problemId = problemId;
        this.contestId = contestId;
        this.collaboratorId = collaboratorId;
        this.status = status;
    }

    public ResourceType getResourceType() {
        return resourceType;
    }

    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public Integer getProblemId() {
        return problemId;
    }

    public void setProblemId(Integer problemId) {
        this.problemId = problemId;
    }

    public Integer getContestId() {
        return contestId;
    }

    public void setContestId(Integer contestId) {
        this.contestId = contestId;
    }

    public Integer getCollaboratorId() {
        return collaboratorId;
    }

    public void setCollaboratorId(Integer collaboratorId) {
        this.collaboratorId = collaboratorId;
    }

    public CollaboratorStatus getStatus() {
        return status;
    }

    public void setStatus(CollaboratorStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CollaboratorDto{" +
                "resourceType=" + resourceType +
                ", problemId=" + problemId +
                ", contestId=" + contestId +
                ", collaboratorId=" + collaboratorId +
                ", status=" + status +
                '}';
    }
}
