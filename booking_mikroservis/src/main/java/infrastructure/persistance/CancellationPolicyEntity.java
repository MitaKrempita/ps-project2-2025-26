package infrastructure.persistance;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;


@Table(name = "cancellation_policies")
@Entity
public class CancellationPolicyEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(name = "policy_name") private String policyName;
    @Column(name = "refund_percentage") private int refundPercentage;

    @JsonIgnore
    @OneToMany(mappedBy = "policy", cascade = CascadeType.REMOVE)
    private List<BookingEntity> bookings;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public int getRefundPercentage() {
        return refundPercentage;
    }

    public void setRefundPercentage(int refundPercentage) {
        this.refundPercentage = refundPercentage;
    }
}
