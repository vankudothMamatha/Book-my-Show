package movie;
import java.util.Scanner;
class bookmyshowswitch
{
int moviechoice, theatrechoice, ticketchoice, seats, timings, paymentchoice;
double PriceOfTicket = 200; 
double gst = 5;            
double discount = 10;
Scanner sc = new Scanner(System.in);
void book()
{
System.out.println("======= Welcome to bookmyshow ======");
System.out.println("please enter your choice of movie to book a show:");
System.out.println("Available Movies:");
System.out.println("1. OG");
System.out.println("2. LittleHearts");
System.out.println("3. KingSlayer");
System.out.println("===================================");
System.out.println("please enter your choice of movie to book:");
moviechoice = sc.nextInt();
switch(moviechoice)
{
case 1 ->
{
System.out.println("you have selected OG movie. ");
System.out.println("1. PVR");
System.out.println("2. INOX");
System.out.print(" please Choose your Theatre: ");
theatrechoice = sc.nextInt();
switch(theatrechoice)
{
case 1 ->
{
System.out.println("You have  selected 'PVR' theatre for show.");
System.out.print(" please select the num of seats:");
seats = sc.nextInt();
switch(seats)
{
case 1 ->
{
System.out.println("you have selected 1 seat for you.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 2 ->
{
System.out.println("you have selected 2 seat with gf.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 3 ->
{
System.out.println("you have selected 3 seat with frnds.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 4 ->
{
System.out.println("you have selected 4 seat with family.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
}
System.out.println("Select Payment Method:");
System.out.println("1. UPI");
System.out.println("2. Card");
System.out.println("3. Net Banking");
System.out.println("4. Cash at Counter");
paymentchoice = sc.nextInt();

switch(paymentchoice)
{
case 1 ->
{
System.out.println(" you have Selected UPI Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 2 ->
{
System.out.println(" you have Selected card Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 3 ->
{
System.out.println(" you have Selected Net Banking Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 4 ->
{
System.out.println(" you have Selected Cash at Counter Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
}
}
case 2 ->
{
System.out.println("You have  selected 'INOX' theatre for show.");
System.out.print(" please select the num of seats:");
seats = sc.nextInt();
switch(seats)
{
case 1 ->
{
System.out.println("you have selected 1 seat for you.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 2 ->
{
System.out.println("you have selected 2 seat with gf.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 3 ->
{
System.out.println("you have selected 3 seat with frnds.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 4 ->
{
System.out.println("you have selected 4 seat with family .");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
}
}
}
System.out.println("Select Payment Method:");
System.out.println("1. UPI");
System.out.println("2. Card");
System.out.println("3. Net Banking");
System.out.println("4. Cash at Counter");
paymentchoice = sc.nextInt();

switch(paymentchoice)
{
case 1 ->
{
System.out.println(" you have Selected UPI Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 2 ->
{
System.out.println(" you have Selected card Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 3 ->
{
System.out.println(" you have Selected Net Banking Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 4 ->
{
System.out.println(" you have Selected Cash at Counter Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
}
}
case 2 ->
{
System.out.println("you have selected LittleHearts movie. ");
System.out.println("1. PVR");
System.out.println("2. INOX");
System.out.print(" please Choose your Theatre: ");
theatrechoice = sc.nextInt();
switch(theatrechoice)
{
case 1 ->
{
System.out.println("You have  selected 'PVR' theatre for show.");
System.out.print(" please select the num of seats:");
seats = sc.nextInt();
switch(seats)
{
case 1 ->
{
System.out.println("you have selected 1 seat for you.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 2 ->
{
System.out.println("you have selected 2 seat with gf.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 3 ->
{
System.out.println("you have selected 3 seat with frnds.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 4 ->
{
System.out.println("you have selected 4 seat with family .");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
}
System.out.println("Select Payment Method:");
System.out.println("1. UPI");
System.out.println("2. Card");
System.out.println("3. Net Banking");
System.out.println("4. Cash at Counter");
paymentchoice = sc.nextInt();

switch(paymentchoice)
{
case 1 ->
{
System.out.println(" you have Selected UPI Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 2 ->
{
System.out.println(" you have Selected card Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 3 ->
{
System.out.println(" you have Selected Net Banking Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 4 ->
{
System.out.println(" you have Selected Cash at Counter Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
}
}
case 2 ->
{
System.out.println("You have  selected 'INOX' theatre for show.");
System.out.print(" please select the num of seats:");
seats = sc.nextInt();
switch(seats)
{
case 1 ->
{
System.out.println("you have selected 1 seat for you.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 2 ->
{
System.out.println("you have selected 2 seat with gf.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 3 ->
{
System.out.println("you have selected 3 seat with frnds.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 4 ->
{
System.out.println("you have selected 4 seat with family.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
}
}
}
System.out.println("Select Payment Method:");
System.out.println("1. UPI");
System.out.println("2. Card");
System.out.println("3. Net Banking");
System.out.println("4. Cash at Counter");
paymentchoice = sc.nextInt();

switch(paymentchoice)
{
case 1 ->
{
System.out.println(" you have Selected UPI Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 2 ->
{
System.out.println(" you have Selected card Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 3 ->
{
System.out.println(" you have Selected Net Banking Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 4 ->
{
System.out.println(" you have Selected Cash at Counter Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
}
}
case 3 ->
{
System.out.println("you have selected KingSlayer movie. ");
System.out.println("1. PVR");
System.out.println("2. INOX");
System.out.print(" please Choose your Theatre: ");
theatrechoice = sc.nextInt();
switch(theatrechoice)
{
case 1 ->
{
System.out.println("You have  selected 'PVR' theatre for show.");
System.out.print(" please select the num of seats:");
seats = sc.nextInt();
switch(seats)
{
case 1 ->
{
System.out.println("you have selected 1 seat for you.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 2 ->
{
System.out.println("you have selected 2 seat with gf.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 3 ->
{
System.out.println("you have selected 3 seat with frnds.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 4 ->
{
System.out.println("you have selected 4 seat with family .");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
}
System.out.println("Select Payment Method:");
System.out.println("1. UPI");
System.out.println("2. Card");
System.out.println("3. Net Banking");
System.out.println("4. Cash at Counter");
paymentchoice = sc.nextInt();

switch(paymentchoice)
{
case 1 ->
{
System.out.println(" you have Selected UPI Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 2 ->
{
System.out.println(" you have Selected card Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 3 ->
{
System.out.println(" you have Selected Net Banking Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 4 ->
{
System.out.println(" you have Selected Cash at Counter Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
}
}
case 2 ->
{
System.out.println("You have  selected 'INOX' theatre for show.");
System.out.print(" please select the num of seats:");
seats = sc.nextInt();
switch(seats)
{
case 1 ->
{
System.out.println("you have selected 1 seat for you.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 2 ->
{
System.out.println("you have selected 2 seat with gf.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 3 ->
{
System.out.println("you have selected 3 seat with frnds.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
case 4 ->
{
System.out.println("you have selected 4 seat with family.");
System.out.println(" please Select Seating:");
System.out.println("1. Ground Level");
System.out.println("2. First Tier");
System.out.println("3. Balcony");
System.out.print(" please Choose your ticketchoice of seating: ");
ticketchoice = sc.nextInt();
switch(ticketchoice)			//level of seats 
{
case 1 ->
{
System.out.println(" you have selected Ground Level seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 2 ->
{
System.out.println(" you have selected First tier seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
case 3 ->
{
System.out.println(" you have selected Balcony seating.");
System.out.println(" please Select Timing foe show:");
System.out.println("1. Morning Show");
System.out.println("2. Evening Show");
System.out.println("3. Night Show");
timings = sc.nextInt();
switch(timings)				//timing of show 
{
case 1 ->
{
System.out.println(" you have selected morning show:");
}
case 2 ->
{
System.out.println(" you have selected Evening show:");
}
case 3 ->
{
System.out.println(" you have selected Night show:");
}
}
}
}
}
}
System.out.println("Select Payment Method:");
System.out.println("1. UPI");
System.out.println("2. Card");
System.out.println("3. Net Banking");
System.out.println("4. Cash at Counter");
paymentchoice = sc.nextInt();

switch(paymentchoice)
{
case 1 ->
{
System.out.println(" you have Selected UPI Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 2 ->
{
System.out.println(" you have Selected card Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 3 ->
{
System.out.println(" you have Selected Net Banking Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
case 4 ->
{
System.out.println(" you have Selected Cash at Counter Payment Method:");
double base = ticketchoice * PriceOfTicket;
double gstAmount = (base * gst) / 100;
double discountAmount = (base * discount) / 100;
double total = base + gstAmount - discountAmount;
System.out.println("=========== BILLING ===========");
System.out.println("Base Ticket Cost      : " + base);
System.out.println("GST (5%)              : " + gstAmount);
System.out.println("Discount (10%)        : " + discountAmount);
System.out.println("Total Amount to Pay   : " + total);
System.out.println("===============================");
System.out.println("=========== ENJOY YOUR SHOW ===========");
}
}
}
}
}
default ->
{
System.out.println("Invalid movie selecion ,please select from above movies. ");
}
}
}
public static void main(String[]args)
{
bookmyshowswitch bms = new bookmyshowswitch();
bms.book();
}
}


























 
