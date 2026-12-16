package maz.client_app;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Item { //Think of this as a DTO

    @JsonProperty("itemId")
    private Long id;

    private String itemName;
    private String description;
}

