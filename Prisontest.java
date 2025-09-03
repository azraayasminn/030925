public class Prisontest {
    public static void main(String[] args) {
        Prisoner bubba = new Prisoner();
        bubba.name = "Bubba";
        bubba.height = 2.08;
        bubba.sentence = 4;
        System.out.println("Bubba");  //prisontest.Prisoner@15db9742

        Prisoner twitch = new Prisoner();
        twitch.name = "Twitch";
        twitch.height = 1.73;
        twitch.sentence = 3;
        System.out.println("Twitch");  //prisontest.Prisoner@6d06d69c

        bubba.think();
        twitch.think();

        System.out.println("Bubba == Twitch"+(bubba == twitch));

        twitch.name = "Bubba";
        twitch.height = 2.08;
        twitch.sentence = 4;

        System.out.println("Setelah disamakan, Bubba == Twitch?" + (bubba == twitch));
        System.out.println("Ref bubba: "+bubba);
        System.out.println("Ref Twitch: "+twitch);

        Camera remote1 = new Camera();
        Camera remote2 = new Camera();

        remote1.play();
        remote2.play();

        Camera remote3 = new Camera();
        Camera remote4 = remote3;

        remote3.play();
        remote4.stop();

        remote1.menu();
        tvP tvRemote = new tvP();
        tvRemote.menu();

    }
}
