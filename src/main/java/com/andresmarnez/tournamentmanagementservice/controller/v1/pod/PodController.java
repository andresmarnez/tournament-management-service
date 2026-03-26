package com.andresmarnez.tournamentmanagementservice.controller.v1.pod;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementservice.mappers.PodMapper;
import com.andresmarnez.tournamentmanagementservice.service.pod.PodService;
import com.andresmarnez.tournamentmanagementserviceapi.contract.PodResource;
import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.exception.PodResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.pod.Pod;
import com.andresmarnez.tournamentmanagementserviceapi.model.pod.PodId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.pod.CreatePodRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.pod.SubmitPodResultRequest;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Path("/tournaments/{tournamentId}/rounds/{roundId}/pods")
public class PodController implements PodResource {

    private final PodService podService;
    private final PodMapper podMapper;

    @Inject
    public PodController(PodService podService, PodMapper podMapper) {
        this.podService = podService;
        this.podMapper = podMapper;
    }

    @Override
    public List<Pod> getPodsForRound(UUID tournamentId, UUID roundId) throws PodResourceException {
        try {
            return podMapper.entityToApi(podService.getPodsForRound(tournamentId, roundId));
        } catch (Exception e) {
            throw new PodResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Pod getPodById(UUID tournamentId, UUID roundId, UUID podId) throws PodResourceException {
        try {
            return podMapper.entityToApi(podService.getPodById(tournamentId, roundId, podId));
        } catch (NotFoundServiceException e) {
            throw new PodResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new PodResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public PodId createPod(UUID tournamentId, UUID roundId, CreatePodRequest request) throws PodResourceException {
        try {
            return podMapper.mapPodId(podService.createPod(tournamentId, roundId, request).uuid);
        } catch (NotFoundServiceException e) {
            throw new PodResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new PodResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }

    @Override
    public Pod submitResult(UUID tournamentId, UUID roundId, UUID podId, SubmitPodResultRequest request) throws PodResourceException {
        try {
            return podMapper.entityToApi(podService.submitResult(tournamentId, roundId, podId, request));
        } catch (NotFoundServiceException e) {
            throw new PodResourceException(e, ErrorType.VALIDATION_ERROR);
        } catch (Exception e) {
            throw new PodResourceException(e, ErrorType.INTERNAL_ERROR);
        }
    }
}
