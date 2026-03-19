import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class OS_tracker {
    static OS_year[] years = new OS_year[15];
    public static void main(String[] args) throws IOException {
//create a scanner object, and put the file name in the String parameter
Scanner scan = new Scanner(new File("Unit4/desktop_os_market_share.csv"));
scan.nextLine();
int i = 0;
while (scan.hasNext()) {
    //get the line
    String line = scan.nextLine();
    //split the CSV line by commas
    String[] commaSplit = line.split(",");

    int Date = Integer.parseInt(commaSplit[0]);
    double Windows = Double.parseDouble(commaSplit[1]);
    double MacOS = Double.parseDouble(commaSplit[2]);
    double Unknown = Double.parseDouble(commaSplit[3]);
    double Linux = Double.parseDouble(commaSplit[4]);
    double ChromeOS = Double.parseDouble(commaSplit[5]);
    double iOS = Double.parseDouble(commaSplit[6]);
    double Android = Double.parseDouble(commaSplit[7]);
    double Playstation = Double.parseDouble(commaSplit[8]);
    double Other = Double.parseDouble(commaSplit[9]);
    OS_year year = new OS_year(Date, Windows, MacOS, Unknown, Linux, ChromeOS, iOS, Android, Playstation, Other);
    years[i] = year;
    i++;
}
scan.close();   
    OS_tracker tracker = new OS_tracker();
    Scanner input = new Scanner(System.in);
    String userInput = "sorigborbgrbriugbuigbruigbuiiubguiebgigkdjfgjdfgkjdfgkjdf";
while (true) {
    System.out.println("This program analyzes the popularity of certain operating systems from 2009 until 2023.");
    System.out.println("The operating systems available are:");
    System.out.println("Windows, MacOS, Unknown, Linux, Chrome OS, iOS, Android, Playstation, and Other.");
    System.out.println("The available data includes: ");
    System.out.println("The OS with the most or least market share in a given year (m/l)");
    System.out.println("A list of all active operating systems in a given year (a)");
    System.out.println("The exact percent market share of a specified OS in a given year (e)");
    System.out.println("The year that a specified OS reached its highest market share (h)");
    System.out.print("What is your selected operation? ");
    userInput = input.nextLine();
    if (userInput.equals("m")) {
        System.out.print("What year? ");
        String tempInput = input.nextLine();
        int year = Integer.parseInt(tempInput);
        String bestOS = tracker.getMostPopular(year); 
        System.out.println("The OS with the most market share in the year " + year + " is " + bestOS);
    } else if (userInput.equals("l")) {
        System.out.print("What year? ");
        String tempInput = input.nextLine();
        int year = Integer.parseInt(tempInput);
        String worstOS = tracker.getLeastPopular(year);
        System.out.println("The OS with the least market share in the year " + year + " is " + worstOS);
    } else if (userInput.equals("a")) {
        System.out.print("What year? ");
        String tempInput = input.nextLine();
        int year = Integer.parseInt(tempInput);
        String allOS = tracker.getActiveOSs(year);
        System.out.println("The operating systems that were active in the year " + year + " were: ");
        System.out.println(allOS);
    } else if (userInput.equals("e")) {
        System.out.print("What year? ");
        String tempInput = input.nextLine();
        int year = Integer.parseInt(tempInput);
        System.out.print("What Type? ");
        String type = input.nextLine();
        String exactOS = tracker.getPercent(year, type);
        System.out.println("In " + year + ", "+ type + " had a market share of: " + exactOS);
    } else if (userInput.equals("h")) {
        System.out.print("What Type? ");
        String type = input.nextLine();
        int whenOS = tracker.getWhenMostPopular(type);
        if (whenOS == 0) {
            System.out.println("I'm sorry, that is an unrecognized OS");
        }else {
            System.out.println("The operating system " + type + " was most popular in the year " + whenOS);
        }
    } else {
        System.out.println("I'm sorry, that isn't a recognized command.");
    }
    System.out.println("Continue? (Y/n)");
    String tempInput = input.nextLine();
    if (tempInput.equals("n")) {
        break;
    }
    
}
input.close();}


    public String getMostPopular(int year) {
        for (OS_year year1 : years) {
            if (year >= 2009 && year <= 2023) {
                if (year == year1.getDate()) {
                    double windows = year1.windows;
                    double macOS = year1.macOS;
                    double unknown = year1.unknown;
                    double linux = year1.linux;
                    double chromeOS = year1.chromeOS;
                    double iOS = year1.iOS;
                    double android = year1.android;
                    double playstation = year1.playstation;
                    double other = year1.other;
                    if (windows > macOS && windows > unknown && windows > linux && windows > chromeOS && windows > iOS && windows > android && windows > playstation && windows > other) {
                        return "Windows";
                    } else if (macOS > windows && macOS > unknown && macOS > linux && macOS > chromeOS && macOS > iOS && macOS > android && macOS > playstation && macOS > other) {
                        return "MacOS";
                    } else if (unknown > windows && unknown > macOS && unknown > linux && unknown > chromeOS && unknown > iOS && unknown > android && unknown > playstation && unknown > other) {
                        return "Unknown";
                    } else if (linux > windows && linux > macOS && linux > unknown && linux > chromeOS && linux > iOS && linux > android && linux > playstation && linux > other) {
                        return "Linux";
                    } else if (chromeOS > windows && chromeOS > macOS && chromeOS > unknown && chromeOS > linux && chromeOS > iOS && chromeOS > android && chromeOS > playstation && chromeOS > other) {
                        return "Chrome OS";
                    } else if (iOS > windows && iOS > macOS && iOS > unknown && iOS > linux && iOS > chromeOS && iOS > android && iOS > playstation && iOS > other) {
                        return "iOS";
                    } else if (android > windows && android > macOS && android > unknown && android > linux && android > chromeOS && android > iOS && android > playstation && android> other) {
                        return "Android";
                    } else if (playstation> windows&& playstation> macOS && playstation> unknown&& playstation> linux&& playstation> chromeOS && playstation> iOS && playstation> android&& playstation> other) {
                        return "PlayStation";
                    } else {
                        return "Other";
                    }
                }
            }
        }
        return "*that is an urecognized year*";
    }

    public String getLeastPopular(int year) {
        for (OS_year year1 : years) {
            if (year >= 2009 && year <= 2023) {
                if (year == year1.getDate()) {
                    double windows = year1.windows;
                    double macOS = year1.macOS;
                    double unknown = year1.unknown;
                    double linux = year1.linux;
                    double chromeOS = year1.chromeOS;
                    double iOS = year1.iOS;
                    double android = year1.android;
                    double playstation = year1.playstation;
                    double other = year1.other;
                    if (windows < macOS && windows < unknown && windows < linux && windows < chromeOS && windows < iOS && windows < android && windows < playstation && windows < other) {
                        return "Windows";
                    } else if (macOS < windows && macOS < unknown && macOS < linux && macOS < chromeOS && macOS < iOS && macOS < android && macOS < playstation && macOS < other) {
                        return "MacOS";
                    } else if (unknown < windows && unknown < macOS && unknown < linux && unknown < chromeOS && unknown < iOS && unknown < android && unknown < playstation && unknown < other) {
                        return "Unknown";
                    } else if (linux < windows && linux < macOS && linux < unknown && linux < chromeOS && linux < iOS && linux < android && linux < playstation && linux < other) {
                        return "Linux";
                    } else if (chromeOS < windows && chromeOS < macOS && chromeOS < unknown && chromeOS < linux && chromeOS < iOS && chromeOS < android && chromeOS < playstation && chromeOS < other) {
                        return "Chrome OS";
                    } else if (iOS < windows && iOS < macOS && iOS < unknown && iOS < linux && iOS < chromeOS && iOS < android && iOS < playstation && iOS < other) {
                        return "iOS";
                    } else if (android < windows && android < macOS && android < unknown && android < linux && android < chromeOS && android < iOS && android < playstation && android< other) {
                        return "Android";
                    } else if (playstation< windows&& playstation< macOS && playstation< unknown&& playstation< linux&& playstation< chromeOS && playstation< iOS && playstation< android&& playstation< other) {
                        return "PlayStation";
                    } else {
                        return "Other";
                    }
                }
            }
        }
        return "*that is an urecognized year*";
    }

    public String getActiveOSs(int year){
        for (OS_year year1 : years) {
            if (year >= 2009 && year <= 2023) {
                if (year == year1.getDate()) {
                    String activeOSs = "";
                    if (year1.windows > 0) {
                        activeOSs += "Windows, ";
                    }
                    if (year1.macOS > 0) {
                        activeOSs += "MacOS, ";
                    }
                    if (year1.unknown > 0) {
                        activeOSs += "Unknown, ";
                    }
                    if (year1.linux > 0) {
                        activeOSs += "Linux, ";
                    }
                    if (year1.chromeOS > 0) {
                        activeOSs += "Chrome OS, ";
                    }
                    if (year1.iOS > 0) {
                        activeOSs += "iOS, ";
                    }
                    if (year1.android > 0) {
                        activeOSs += "Android, ";
                    }
                    if (year1.playstation > 0) {
                        activeOSs += "PlayStation, ";
                    }
                    if (year1.other > 0) {
                        activeOSs += "Other, ";
                    }
                    return activeOSs;
                }
            }
        }
        return "*that is an urecognized year*";
    }

    public String getPercent(int year, String type) {
        for (OS_year year1 : years) {
            if (year >= 2009 && year <= 2023) {
                if (year == year1.getDate()) {
                    if (type.equals("Windows") || type.equals("windows")) {
                        return (year1.windows + "%");
                    } else if (type.equals("macOS") || type.equals("MacOS") || type.equals("macos")){
                        return (year1.macOS + "%");
                    } else if (type.equals("unknown") || type.equals("Unknown")){
                        return (year1.unknown + "%");
                    } else if (type.equals("linux") || type.equals("Linux")){
                        return (year1.linux + "%");
                    } else if (type.equals("ChromeOS") || type.equals("chromeOS") || type.equals("chromeos")){
                        return (year1.chromeOS + "%");
                    } else if (type.equals("iOS") || type.equals("ios")){
                        return (year1.iOS + "%");
                    } else if (type.equals("android") || type.equals("Android")){
                        return (year1.android + "%");
                    } else if (type.equals("playstation") || type.equals("PlayStation") || type.equals("Playstation")){
                        return (year1.playstation + "%");
                    } else {return "other: " + year1.other;}
                }
            }
        }
        return "*that is an urecognized year*";
    }

    public int getWhenMostPopular(String type) {
        int bestYear = 0;
        double popularity = 0;
        for(OS_year year1 : years) {
            if (type.equals("Windows") || type.equals("windows")) {
                if (year1.windows > popularity) {
                    bestYear = year1.date;
                    popularity = year1.windows;
                }
            } else if (type.equals("macOS") || type.equals("MacOS") || type.equals("macos")){
                if (year1.macOS > popularity) {
                    bestYear = year1.date;
                    popularity = year1.macOS;
                }
            } else if (type.equals("unknown") || type.equals("Unknown")){
                if (year1.unknown > popularity) {
                    bestYear = year1.date;
                    popularity = year1.unknown;
                }
            } else if (type.equals("linux") || type.equals("Linux")){
                if (year1.linux > popularity) {
                    bestYear = year1.date;
                    popularity = year1.linux;
                }
            } else if (type.equals("ChromeOS") || type.equals("chromeOS") || type.equals("chromeos")){
                if (year1.chromeOS > popularity) {
                    bestYear = year1.date;
                    popularity = year1.chromeOS;
                }
            } else if (type.equals("iOS") || type.equals("ios")){
                if (year1.iOS > popularity) {
                    bestYear = year1.date;
                    popularity = year1.iOS;
                }
            } else if (type.equals("android") || type.equals("Android")){
                if (year1.android > popularity) {
                    bestYear = year1.date;
                    popularity = year1.android;
                }
            } else if (type.equals("playstation") || type.equals("PlayStation") || type.equals("Playstation")){
                if (year1.playstation > popularity) {
                    bestYear = year1.date;
                    popularity = year1.playstation;
                }                    
            } else if (type.equals("other") || type.equals("Other")) {
                if (year1.other > popularity) {
                    bestYear = year1.date;
                    popularity = year1.other;
                }
            }

        }
    return bestYear;    
    }
}




