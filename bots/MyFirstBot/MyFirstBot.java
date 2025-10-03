import java.util.List;

import org.example.Vector2;

import dev.robocode.tankroyale.botapi.*;
import dev.robocode.tankroyale.botapi.events.*;

// ------------------------------------------------------------------
// MyFirstBot
// ------------------------------------------------------------------
// A sample bot original made for Robocode by Mathew Nelson.
// Ported to Robocode Tank Royale by Flemming N. Larsen.
//
// Probably the first bot you will learn about.
// Moves in a seesaw motion, and spins the gun around at each end.
// ------------------------------------------------------------------
public class MyFirstBot extends Bot {

    // The main method starts our bot
    public static void main(String[] args) {
        new MyFirstBot().start();
    }

    // Constructor, which loads the bot config file
    MyFirstBot() {
        super(BotInfo.fromFile("MyFirstBot.json"));
    }

    // Called when a new round is started -> initialize and do some movement
    @Override
    public void run() {
        // Repeat while the bot is running
        this.setBodyColor(Color.LIME);
        this.setRadarTurnRate(999);
        this.setGunTurnRate(999);
        this.setAdjustRadarForBodyTurn(false);
        this.setAdjustGunForBodyTurn(false);
        while (isRunning()) {
            turnGunLeft(360);
            // turnRadarLeft(360);
            // forward(100);
            // turnGunRight(360);
            // back(100);
            // turnGunRight(360);
        }
    }


    // We saw another bot -> fire!
    @Override
    public void onScannedBot(ScannedBotEvent e) {
        if (phase == BotPhase.SCAN) {
            lastScannedBots.add(e);
            
        }
        // fire(3);
        // fire(1);
    }

    private enum BotPhase {
        SCAN,
        DEFENSE
    };

    private BotPhase phase = BotPhase.SCAN;

    private List<ScannedBotEvent> lastScannedBots = new List<ScannedBotEvent>();

    protected void scanForBots() {
        Vector2 centrepoint = new Vector2(0, 0);
        int n = 0;
        for (ScannedBotEvent scannedBotEvent : lastScannedBots) {
            Vector2 thisBotPosition = new Vector2(scannedBotEvent.getX(), scannedBotEvent.getY());
            centrepoint = centrepoint.add(thisBotPosition);
            n++;
        }

        centrepoint = new Vector2(centrepoint.getX() / n, centrepoint.getY() / n);
        Vector2 position = new Vector2(getX(), getY());
        Vector2 delt = centrepoint.subtract(position);
        doule ngle = 
        
    }

    // We were hit by a bullet -> turn perpendicular to the bullet
    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        // Calculate the bearing to the direction of the bullet
        var bearing = calcBearing(e.getBullet().getDirection());

        // Turn 90 degrees to the bullet direction based on the bearing
        turnLeft(90 - bearing);
    }
}
