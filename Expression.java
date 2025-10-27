import java.time.LocalDateTime;

public record Expression(String text, double result, LocalDateTime timestamp) {
    public Expression(String text, double result) {
        this(text, result, LocalDateTime.now());
    }
}
