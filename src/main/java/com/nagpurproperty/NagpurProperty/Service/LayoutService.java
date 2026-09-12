package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.LayoutDto.LayoutHoldRequest;
import com.nagpurproperty.NagpurProperty.DTO.LayoutDto.LayoutRequestDto;
import com.nagpurproperty.NagpurProperty.Entity.Layout;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LayoutStatus;
import com.nagpurproperty.NagpurProperty.Mapper.LayoutMapper;
import com.nagpurproperty.NagpurProperty.Repository.LayoutRepository;
import com.nagpurproperty.NagpurProperty.Repository.ProjectRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LayoutService {
    @Autowired
    private LayoutRepository layoutRepository;
    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private LayoutMapper layoutMapper;
    public Layout createLayout(LayoutRequestDto layoutRequestDto) {
        Layout layout = layoutMapper.toEntity(layoutRequestDto);

        Project project = projectRepository.findById(layoutRequestDto.getProjectId())
                .orElseThrow(() -> new EntityNotFoundException("Project Id is not found " + layoutRequestDto.getProjectId()));
        layout.setProject(project);

        // Force set status to AVAILABLE regardless of input
        layout.setLayoutStatus(LayoutStatus.AVAILABLE);

        return layoutRepository.save(layout);
    }

    public List<Layout> showLayout() {
        return layoutRepository.findAll();
    }

    public Layout showLayoutById(Long id) {
        return layoutRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Id is not found "+id));
    }

    public List<Layout> getLayoutsByProjectId(Long projectId) {
        return layoutRepository.findByProjectId(projectId);
    }


    public Layout updateLayout(Long id, LayoutRequestDto layoutDto) {
        Layout layout = layoutRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Layout not found with ID: " + id));

        layout.setPlotNo(layoutDto.getPlotNo());
        layout.setSize(layoutDto.getSize());
        layout.setPlotAreaSqMt(layoutDto.getPlotAreaSqMt());
        layout.setPlotType(layoutDto.getPlotType());
        layout.setPlotFacing(layoutDto.getPlotFacing());

        Project project = projectRepository.findById(layoutDto.getProjectId())
                .orElseThrow(() -> new EntityNotFoundException("Project not found with ID: " + layoutDto.getProjectId()));
        layout.setProject(project);

        return layoutRepository.save(layout);
    }
    public void deleteLayout(Long layoutId) {
        Layout layout = layoutRepository.findById(layoutId)
                .orElseThrow(() -> new EntityNotFoundException("Layout not found with ID: " + layoutId));
        layoutRepository.delete(layout);
    }

    public Layout holdLayout(Long id, LayoutHoldRequest layoutHoldRequest) {
        Layout layout=layoutRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Id is not found"+id));
        if (layout.getLayoutStatus() == LayoutStatus.BOOKED) {
            throw new IllegalStateException("Layout is already booked. Status cannot be changed.");
        }


        layout.setLayoutStatus(layoutHoldRequest.getLayoutStatus());


        return layoutRepository.save(layout);
    }
}
