import java.util.List;

import controller.HotelPrinter;
import controller.MainController;
import controller.MotionEvent;
import models.Hotel;
import models.HotelBuilder;

public class Main {

  public static void main(String[] args) {

    Hotel hotel = HotelBuilder.hotel(2, 1, 2);

    MainController controller = new MainController();
    HotelPrinter printer = new HotelPrinter();

    List<MotionEvent> events = List.of(
        new MotionEvent(1, 2, true),
        new MotionEvent(1, 2, false)
    );

    controller.control(hotel);
    printer.print(hotel);

    for (MotionEvent event : events) {
      hotel.applyMotion(event.getFloor(), event.getSubCorridor(), event.hasMotion());
      controller.control(hotel);
      printer.print(hotel);
    }
  }

}
