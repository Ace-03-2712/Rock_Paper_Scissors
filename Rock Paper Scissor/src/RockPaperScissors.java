import java.util.Random;

//Backend
public class RockPaperScissors {

    //all the choices that a computer can choose
    private static final String[] computerChoices = {"Rock", "Paper", "Scissors"};

    public String getComputerChoice() {
        return computerChoice;
    }

    public int getComputerScore() {
        return computerScore;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    //store the computer choice so that we can retrieve the value and display it to the frontend
    private String computerChoice;

    //store the scores so that we can retrieve the values and displays to the frontend
    private int computerScore, playerScore;

    //use to generate a random number to randomly choose an option for the computer
    private Random random;

    //constructor - to initialize random obj
    public RockPaperScissors(){
        random = new Random();
    }

    //call this method to begin playing rock paper scissor
    //playerchoice - is the choice made by the player
    //this method will return the result of the game
    public String playRockPaperScissor(String playerChoice){
        computerChoice = computerChoices[random.nextInt(computerChoices.length)];

        //indiating the result of the game
        String result = null;

        //evaluate the winner
        if(computerChoice.equals("Rock")){
            if(playerChoice.equals("paper")){
                result = "Player Wins";
                playerScore++;
            } else if (playerChoice.equals("Scissors")) {
                result = "Computer Wins";
                computerScore++;
            }else {
                result = "Draw";
            }
        }
        else if(computerChoice.equals("Paper")){
            if(playerChoice.equals("Scissors")){
                result = "Player Wins";
                playerScore++;
            } else if (playerChoice.equals("Rock")) {
                result = "Computer Wins";
                computerScore++;
            }else {
                result = "Draw";
            }
        }
        else if(computerChoice.equals("Scissors")){
            //computer chooses scissors
            if(playerChoice.equals("Rock")){
                result = "Player Wins";
                playerScore++;
            } else if (playerChoice.equals("Paper")) {
                result = "Computer Wins";
                computerScore++;
            }else {
                result = "Draw";
            }
        }
        return result;
    }
}