package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Audio prompt after card insertion","Terminal QA","Audio guidance","Reported","TERM-SF-10",LocalDate.now().plusDays(2),"Start with audio mode enabled and repeat the payment journey.",7));
  repo.insert("2",new DeskRecord.Input("Numeric keypad orientation","Field testing","Tactile controls","Retesting","TERM-WE-16",LocalDate.now().plusDays(6),"Compare tactile landmarks with the original test setup.",5));
  repo.insert("3",new DeskRecord.Input("Contrast on total screen","Access representative","Screen legibility","Verified","TERM-NL-22",LocalDate.now().plusDays(10),"Repeated the totals screen check; text remained legible in the test lighting.",4));
  repo.insert("4",new DeskRecord.Input("Headphone jack discovery","Terminal QA","Audio guidance","Reported","TERM-SD-20",LocalDate.now().plusDays(14),"Retest headphone discovery from the idle screen.",6));
  repo.insert("5",new DeskRecord.Input("Clear and confirm keys","Field testing","Tactile controls","Retesting","TERM-BK-12",LocalDate.now().plusDays(18),"Confirm clear and confirm keys by touch before entering the test PIN.",8));
  repo.insert("6",new DeskRecord.Input("Receipt prompt glare","Access representative","Screen legibility","Verified","TERM-AX-42",LocalDate.now().plusDays(22),"Repeated the receipt task under the original overhead lighting.",4));
  }};
 }
}
