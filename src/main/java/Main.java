import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===명언 앱===");

        List<WiseSaying> wiseSayings = new ArrayList<>();
        int lastId = 0;

        while (true) {
            System.out.println("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("종료"))
                return;
            if (cmd.equals("등록")) {
                System.out.println("명언 : ");
                String content = sc.nextLine();
                System.out.println("작가 : ");
                String author = sc.nextLine();

                WiseSaying wiseSaying = new WiseSaying();
                wiseSaying.id = ++lastId;
                wiseSaying.content = content;
                wiseSaying.author = author;

                wiseSayings.add(wiseSaying);
                System.out.println(lastId + "번 명언 등록되었습니다.");
            } else if (cmd.equals("목록")) {
                for (int i = wiseSayings.size() - 1; i >= 0; i--) {
                    WiseSaying listWs = wiseSayings.get(i);
                    System.out.println("%d / %s / %s".formatted(listWs.id, listWs.content, listWs.author));
                }
            } else if (cmd.startsWith("삭제")) {
                int id = Integer.parseInt(cmd.split("=")[1]);
                int founded = -1;

                for (int i = 0; i < wiseSayings.size(); i++) {
                    if (wiseSayings.get(i).id == id) {
                        founded = i;
                        break;
                    }
                }
                if (founded == -1) {
                    System.out.println(id + "번 명언은 존재하지 않습니다.");
                } else {
                    wiseSayings.remove(founded);
                    System.out.println(id + "번 명언을 삭제했습니다.");
                }

            } else if (cmd.startsWith("수정")) {
                int id = Integer.parseInt(cmd.split("=")[1]);

                WiseSaying foundedWs = null;
                for (WiseSaying ws : wiseSayings) {
                    if (ws.id == id) {
                        foundedWs = ws;
                    }
                }
                if (foundedWs == null) {
                    System.out.println(id + "해당 명언이 존재하지 않습니다.");
                } else {
                    System.out.println("기존 명언 : " + foundedWs.content);
                    System.out.println("수정 명언 : ");
                    foundedWs.content = sc.nextLine();

                    System.out.println("기존 작가 : " + foundedWs.author);
                    System.out.println("수정 작가 : ");
                    foundedWs.author = sc.nextLine();

                    System.out.println(id + "번 명언 수정 완료");
                }

            }
        }
    }
}

class WiseSaying {
    int id = 0;
    String content = "";
    String author = "";
}
