package OVchipkaart;

public class anoniemeChipkaart {

	private int saldo = 15;
	
	private String status;
	
	public void setSaldo(int nieuwesaldo) {
		saldo = nieuwesaldo;
	}
	
	public void setstatus(String nieuwestatus) {
		status = nieuwestatus;
	}
	
	public String getstatus() {
		return status;
	}

	public int getSaldo() {
		return saldo;
	}
	
	public int opwaarderen(int bedrag) {
	    int oud = saldo;
	    saldo += bedrag;
	    return oud;
	}


}

