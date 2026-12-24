package gitHelper.backend.services.ai;

import java.util.List;

import gitHelper.backend.dto.CitationDto;


public record RetrievedContext 
(
    List<CitationDto> citations,
    String contextText
)
{
    
}

