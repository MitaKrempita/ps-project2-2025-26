package rs.raf;

import java.io.Serializable;

public class AdventureEventDTO implements Serializable {
    private Long adventureId;
    private Long guideId;
    private String action;

    public AdventureEventDTO() {}

    public AdventureEventDTO(Long adventureId, Long guideId, String action) {
        this.adventureId = adventureId;
        this.guideId = guideId;
        this.action = action;
    }

    public Long getAdventureId() { return adventureId; }
    public void setAdventureId(Long adventureId) { this.adventureId = adventureId; }

    public Long getGuideId() { return guideId; }
    public void setGuideId(Long guideId) { this.guideId = guideId; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    @Override
    public String toString() {
        return "AdventureEventDTO{" +
                "adventureId=" + adventureId +
                ", guideId=" + guideId +
                ", action='" + action + '\'' +
                '}';
    }
}
