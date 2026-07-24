public class MainGuild {

    public static void main(String[] args) {

        GuildBoard guild = new GuildBoard();

        Hero hero1 = new Hero("Alucard");
        Hero hero2 = new Hero("Miya");
        Hero hero3 = new Hero("Gatotkaca");

        guild.addMember(hero1);
        guild.addMember(hero2);
        guild.addMember(hero3);

        guild.terbitkanMisi("Kalahkan Lord Abyss");
    }

}