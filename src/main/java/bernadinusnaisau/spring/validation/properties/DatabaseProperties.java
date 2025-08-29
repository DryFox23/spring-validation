package bernadinusnaisau.spring.validation.properties;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Data
@AllArgsConstructor
@Validated
@ConfigurationProperties(prefix = "database")
public class DatabaseProperties {

    @NotBlank
    private String username;

    @NotBlank
    private String password;
}
