package strings;
public class CntSubfreq {

	public static void main(String[] args) {
		String s="we work to live and live to be happy live";
		String sub="live";
		String []w=s.split(" ");
		int cnt=0;
		for(int i=0;i<w.length;i++) {
			if(w[i].equals(sub)) {
				cnt++;
			}
		}
		System.out.println(cnt);
	}

}
