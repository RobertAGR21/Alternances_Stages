package ga.inptic.stages.dto;

import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

public class CandidatureFormDto {

    @NotNull(message = "L'offre sélectionnée est obligatoire.")
    private Long offreId;

    @NotNull(message = "Veuillez joindre votre CV.")
    private MultipartFile cvFile;

    private String messageMotivation;

    public Long getOffreId() { return offreId; }
    public void setOffreId(Long offreId) { this.offreId = offreId; }
    public MultipartFile getCvFile() { return cvFile; }
    public void setCvFile(MultipartFile cvFile) { this.cvFile = cvFile; }
    public String getMessageMotivation() { return messageMotivation; }
    public void setMessageMotivation(String messageMotivation) { this.messageMotivation = messageMotivation; }
}