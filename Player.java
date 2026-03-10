
public class Player {

    private String name;
    private String position;
    private double ppg;
    private double fgPercent;
    private double ftPercent;
    private double threePtPercent;

    public Player(){ // default constructor
        name = "";
        position = "";
        ppg = 0.0;
        fgPercent = 0.0;
        ftPercent = 0.0;
        threePtPercent = 0.0;
    }


    public Player(String name, String position, double pointsPerGame, double fieldGoalPercentage, double freeThrowPercentage,
                  double threePtPercentage){ //overloaded constructor
        this.name = name;
        this.position = "";
        setPosition(position);
        this.ppg = pointsPerGame;
        this.fgPercent = fieldGoalPercentage;
        this.ftPercent = freeThrowPercentage;
        this.threePtPercent = threePtPercentage;
    }
    //getter methods
    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public double getPPGame() {
        return ppg;
    }

    public double getFGPercentage() {
        return fgPercent;
    }

    public double getFTPercentage() {
        return ftPercent;
    }

    public double get3PtPercentage() {
        return threePtPercent;
    }
    //setter methods

    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        if (position==null){
            return;
        }
        if(position.equalsIgnoreCase("center") || position.equalsIgnoreCase("guard") || position.equalsIgnoreCase("forward")){
            this.position = position.toLowerCase();
        }
    }

    public void setPpg(double ppg) {
        this.ppg = ppg;
    }

    public void setFgPercent(double fgPercent) {
        this.fgPercent = fgPercent;
    }

    public void setFtPercent(double ftPercent) {
        this.ftPercent = ftPercent;
    }

    public void setThreePtPercent(double threePtPercent) {
        this.threePtPercent = threePtPercent;
    }
    //toString method
    public String toString(){
        return  name + " " + position + " " + ppg + " " + fgPercent + " " + ftPercent + " " + threePtPercent;
    }

    public boolean equals(Object a){
        if (a == null){ //make sure it isn't null
            return false;
        }
        if (this == a){ //see theyre aliases of each other
            return true;
        }
        if (!(a instanceof Player)){// make sure its actually an object of the player class
            return false;
        }
        Player player = (Player) a;

        if(this.name.equals(player.name) && this.position.equals(player.position) && this.fgPercent == player.fgPercent && this.ftPercent == player.ftPercent){
            return true;
        }
        return false;
    }
}
