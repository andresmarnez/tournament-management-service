package com.andresmarnez.tournamentmanagementservice.service.pod;

import com.andresmarnez.tournamentmanagementservice.model.PodEntity;
import com.andresmarnez.tournamentmanagementserviceapi.requests.pod.CreatePodRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.pod.SubmitPodResultRequest;

import java.util.List;
import java.util.UUID;

public interface PodService {

    List<PodEntity> getPodsForRound(UUID tournamentId, UUID roundId);

    PodEntity getPodById(UUID tournamentId, UUID roundId, UUID podId);

    PodEntity createPod(UUID tournamentId, UUID roundId, CreatePodRequest request);

    PodEntity submitResult(UUID tournamentId, UUID roundId, UUID podId, SubmitPodResultRequest request);
}
