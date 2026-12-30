interface Actor {
    void performScene(String line);
}

class BatManRole implements Actor {
    String actorName;

    BatManRole(String actorName) {
        this.actorName = actorName;
    }

    @Override
    public void performScene(String line) {
        System.out.println("I am Batman : " + actorName);
        System.out.println(line);
    }
}

class AmericanPsychoRole implements Actor {
    String actorName;

    AmericanPsychoRole(String actorName) {
        this.actorName = actorName;
    }

    @Override
    public void performScene(String line) {
        System.out.println("I am patrick bateman : " + actorName);
        System.out.println(line);
    }
}

public class ActorPolymorphism {
    static void main() {
        Actor batman = new BatManRole("Christian Bale");
        Actor modernBatman = new BatManRole("Robert Pattinson");
        Actor bateman = new AmericanPsychoRole("Christian Bale");

        directScene(modernBatman, "I am vengence");
        directScene(bateman, "I have to return some videotapes.");
    }

    static void directScene(Actor actor, String line) {
        System.out.println("Action!");
        actor.performScene(line);
        System.out.println("Cut!");
        System.out.println();
    }
}
