package cabinetMedical.mvc.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ChargeDTO {
    
    private Long idCharge;
    private String libelle;
    private String description;
    private BigDecimal montant;
    private LocalDate dateCharge;
    private String typeCharge;
    private String categorie;
    private Boolean recurrent;
    private Integer frequenceMois;
    private Long idCabinet;
    private String nomCabinet; // Pour l'affichage
    
    // Constructeurs
    public ChargeDTO() {}
    
    public ChargeDTO(Long idCharge, String libelle, String description, BigDecimal montant,
                   LocalDate dateCharge, String typeCharge, String categorie,
                   Boolean recurrent, Integer frequenceMois, Long idCabinet, String nomCabinet) {
        this.idCharge = idCharge;
        this.libelle = libelle;
        this.description = description;
        this.montant = montant;
        this.dateCharge = dateCharge;
        this.typeCharge = typeCharge;
        this.categorie = categorie;
        this.recurrent = recurrent;
        this.frequenceMois = frequenceMois;
        this.idCabinet = idCabinet;
        this.nomCabinet = nomCabinet;
    }
    
    // Getters and Setters
    public Long getIdCharge() { return idCharge; }
    public void setIdCharge(Long idCharge) { this.idCharge = idCharge; }
    
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }
    
    public LocalDate getDateCharge() { return dateCharge; }
    public void setDateCharge(LocalDate dateCharge) { this.dateCharge = dateCharge; }
    
    public String getTypeCharge() { return typeCharge; }
    public void setTypeCharge(String typeCharge) { this.typeCharge = typeCharge; }
    
    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    
    public Boolean getRecurrent() { return recurrent; }
    public void setRecurrent(Boolean recurrent) { this.recurrent = recurrent; }
    
    public Integer getFrequenceMois() { return frequenceMois; }
    public void setFrequenceMois(Integer frequenceMois) { this.frequenceMois = frequenceMois; }
    
    public Long getIdCabinet() { return idCabinet; }
    public void setIdCabinet(Long idCabinet) { this.idCabinet = idCabinet; }
    
    public String getNomCabinet() { return nomCabinet; }
    public void setNomCabinet(String nomCabinet) { this.nomCabinet = nomCabinet; }
}
