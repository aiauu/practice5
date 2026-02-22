import java.util.*;

class Logger {
    private static Logger instance;
    private String level = "INFO";
    private Logger() {}
    public static synchronized Logger getInstance() {
        if (instance == null) instance = new Logger();
        return instance;
    }
    public void setLevel(String lvl) { level = lvl; }
    public void log(String msg, String msgLevel) {
        List<String> order = Arrays.asList("INFO","WARNING","ERROR");
        if(order.indexOf(msgLevel) >= order.indexOf(level))
            System.out.println(msgLevel + ": " + msg);
    }
}

class Report {
    String header, content, footer;
    void show() { System.out.println(header+"\n"+content+"\n"+footer+"\n"); }
}
interface IReportBuilder {
    void setHeader(String h); void setContent(String c); void setFooter(String f); Report getReport();
}
class TextReportBuilder implements IReportBuilder {
    Report r = new Report();
    public void setHeader(String h){ r.header=h; } 
    public void setContent(String c){ r.content=c; } 
    public void setFooter(String f){ r.footer=f; } 
    public Report getReport(){ return r; }
}


class Weapon implements Cloneable { String name; int dmg; public Weapon clone(){try{return (Weapon)super.clone();}catch(Exception e){return null;}} }
class Armor implements Cloneable { String name; int def; public Armor clone(){try{return (Armor)super.clone();}catch(Exception e){return null;}} }
class Skill implements Cloneable { String name; public Skill clone(){try{return (Skill)super.clone();}catch(Exception e){return null;}} }

class Character implements Cloneable {
    int hp,str,agi,intel;
    Weapon w; Armor a; List<Skill> skills = new ArrayList<>();
    public Character clone() {
        try {
            Character c = (Character)super.clone();
            c.w = this.w.clone();
            c.a = this.a.clone();
            c.skills = new ArrayList<>();
            for(Skill s:this.skills) c.skills.add(s.clone());
            return c;
        } catch(Exception e){ return null; }
    }
    void show() {
        System.out.println("HP:"+hp+" STR:"+str+" AGI:"+agi+" INT:"+intel+" W:"+w.name+" A:"+a.name+" Skills:"+skills.size());
    }
}


public class прак5 {
    public static void main(String[] args) {
        Logger log = Logger.getInstance();
        log.setLevel("WARNING");
        log.log("Info msg","INFO"); 
        log.log("Warn msg","WARNING");
        log.log("Error msg","ERROR");

        
        IReportBuilder builder = new TextReportBuilder();
        builder.setHeader("Report Header");
        builder.setContent("Report Content");
        builder.setFooter("Report Footer");
        builder.getReport().show();

        Character hero = new Character();
        hero.hp=100; hero.str=50; hero.agi=30; hero.intel=20;
        hero.w = new Weapon(); hero.w.name="Sword"; hero.w.dmg=10;
        hero.a = new Armor(); hero.a.name="Shield"; hero.a.def=5;
        hero.skills.add(new Skill(){ { name="Fireball"; } });
        
        Character clone = hero.clone();
        clone.hp=200; clone.w.name="Axe"; clone.skills.get(0).name="Icebolt";
        
        hero.show();
        clone.show();
    }
}