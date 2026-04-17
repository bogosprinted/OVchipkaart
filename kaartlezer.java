package OVchipkaart;

public class kaartlezer {

	
	public void inchecken(anoniemeChipkaart kaart) {
        if (kaart.getSaldo() >= 10) {
            System.out.println("Je bent succesvol ingecheckt.");
           kaart.setstatus("ingechekt");
        } else {
            System.out.println("Je hebt niet genoeg saldo.");
            kaart.setstatus("uitgecheckt");
        }
    }
	
	public void uitchecken(anoniemeChipkaart kaart) {
		int ritprijs= 4;
		 if (kaart.getSaldo() >= ritprijs) {

		 kaart.setSaldo(kaart.getSaldo() - ritprijs);

		        System.out.println("Je bent succesvol uitgecheckt.");
		        System.out.println("Ritprijs: " + ritprijs);

		        System.out.println("Nieuw saldo: " + kaart.getSaldo());

		        kaart.setstatus("uitgecheckt");

		    } else {
		        System.out.println("Onvoldoende saldo om uit te checken.");
		        kaart.setstatus("ingecheckt");
		    }
	}
}