//package tz.org.tirdo.zulfa1.Model;
//
//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.Setter;
//
//import java.time.LocalDateTime;
//
//public class Menu {
//}
package tz.org.tirdo.zulfa1.Model;
import jakarta.persistence.*;
        import lombok.Setter;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "menu")
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long menu_id;

    @Column(nullable = false, unique = true)
    private String itemName;

    @Column(nullable = false)
    private  String description;

    @Column(nullable = false, unique = false)
    private  double price;

    @Column(nullable = false, unique = false)
    private  String category;

    @Column(nullable = false, unique = false)
    private boolean isAvailable;

    @Column(nullable = false, unique = false)
    private LocalDateTime createdAt;

    @Column(nullable = false, unique = false)
    private LocalDateTime  updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }




}
