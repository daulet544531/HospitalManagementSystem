public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        if (date != null && !date.trim().isEmpty()) {
            this.date = date;
        } else {
            this.date = "Not assigned";
        }
        if (time != null && !time.trim().isEmpty()) {
            this.time = time;
        } else {
            this.time = "Not assigned";
        }
        if (room != null && !room.trim().isEmpty()) {
            this.room = room;
        } else {
            this.room = "Not assigned";
        }

    }

    @Override
    public String toString() {
        return "Date: " + date + " , Time: " + time + " , Room: " + room;
    }
}