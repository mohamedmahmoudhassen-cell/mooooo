package cinemasystem;

import java.util.Date;

public class Showtime {
   private int showtime;
   private Date Starttime;
   Movie movie;
   private int hall;
   private int availableseats;

   public Showtime(int showtime, Date starttime, Movie movie, int hall, int availableseats) {
      this.showtime = showtime;
      this.Starttime = starttime;
      this.movie = movie;
      this.hall = hall;
      this.availableseats = availableseats;
   }

   public int getShowtime() {
      return this.showtime;
   }

   public void setShowtime(int showtime) {
      this.showtime = showtime;
   }

   public Date getStarttime() {
      return this.Starttime;
   }

   public void setStarttime(Date starttime) {
      this.Starttime = starttime;
   }

   public Movie getMovie() {
      return this.movie;
   }

   public void setMovie(Movie movie) {
      this.movie = movie;
   }

   public int getHall() {
      return this.hall;
   }

   public void setHall(int hall) {
      this.hall = hall;
   }

   public int getAvailableseats() {
      return this.availableseats;
   }

   public void setAvailableseats(int availableseats) {
      this.availableseats = availableseats;
   }
}
