import java.util.ArrayList;
import java.util.List;

public class GuildBoard {

    private List<GuildMember> daftarMember = new ArrayList<>();

    public void addMember(GuildMember m) {
        daftarMember.add(m);
    }

    public void terbitkanMisi(String namaMisi) {

        // Memanggil LoggerSingleton agar semua log penerbitan misi
        // dicatat pada satu objek logger yang sama.
        LoggerSingleton.getInstance().catat("Misi baru diterbitkan: " + namaMisi);

        for (GuildMember member : daftarMember) {
            member.terimaMisi(namaMisi);
        }
    }

}