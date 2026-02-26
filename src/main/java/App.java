import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    private Scanner sc = new Scanner(System.in);
    private int lastID = 0;
    private List<WiseSaying> wiseSayings = new ArrayList<>();


    public void run() {
        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.println("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("종료"))
                break;
            if (cmd.equals("등록")) {
                actionWrite();
            } else if (cmd.equals("목록")) {
                actionList();
            } else if (cmd.startsWith("삭제")) {
                actionDelete(cmd);
            } else if (cmd.startsWith("수정")) {
                actionModity(cmd);
            }
        }
    }

    private void actionModity(String cmd) {
        int id = Integer.parseInt(cmd.split("=")[1]);
        WiseSaying wiseSaying = findById(id);

        if (wiseSaying == null) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
        } else {
            System.out.println("명언(기존)" + wiseSaying.getContent());
            System.out.println("명언 : ");
            String content = sc.nextLine();
            System.out.println("작가(기존)" + wiseSaying.getAuthor());
            System.out.println("작가 : ");
            String author = sc.nextLine();

            System.out.println(id + "번 명언이 수정되었습니다.");
            modity(wiseSaying, content, author);
        }
    }

    private void modity(WiseSaying wiseSaying, String content, String author) {
        wiseSaying.setContent(content);
        wiseSaying.setAuthor(author);
    }

    private WiseSaying findById(int id) {
        int foundedIndex = findIndexById(id);

        if (foundedIndex == -1) {
            return null;
        } else {
            return wiseSayings.get(foundedIndex);
        }
    }

    private int findIndexById(int id) {
        for (int i = 0; i < wiseSayings.size(); i++) {
            WiseSaying foundedWs = wiseSayings.get(i);
            if (foundedWs.getId() == id) {
                return i;
            }
        }
        return -1;
    }

    private void actionDelete(String cmd) {

        int id = Integer.parseInt(cmd.split("=")[1]);
        boolean rst = delete(id);
        if (!rst) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
        } else {
            System.out.println(id + "번 명언이 삭제되었습니다.");
        }
    }

    private boolean delete(int id) {
        //찾기
        int founded = -1;
        for (int i = 0; i < wiseSayings.size(); i++) {
            if (wiseSayings.get(i).getId() == id) {
                founded = i;
            }
        }
        if (founded == -1) {
            return false;
        } else {
            wiseSayings.remove(founded);
            return true;
        }
    }

    private void actionList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        List<WiseSaying> wiseSayingList = findList();

        for (WiseSaying findWs : wiseSayingList) {
            System.out.println("%d / %s / %s".formatted(findWs.getId(), findWs.getAuthor(), findWs.getContent()));
        }
    }

    private List<WiseSaying> findList() {
        List<WiseSaying> wiseSayingList = new ArrayList<>();

        for (int i = wiseSayings.size() - 1; i >= 0; i--) {
            WiseSaying foundedWs = wiseSayings.get(i);
            wiseSayingList.add(foundedWs);
        }
        return wiseSayingList;
    }

    private void actionWrite() {
        System.out.println("명언 : ");
        String content = sc.nextLine();
        System.out.println("작가 : ");
        String author = sc.nextLine();
        write(content, author);
        System.out.println(lastID + "번 명언이 등록되었습니다.");
    }

    private void write(String content, String author) {
        WiseSaying wiseSaying = new WiseSaying();
        wiseSaying.setContent(content);
        wiseSaying.setAuthor(author);
        wiseSaying.setId(++lastID);

        wiseSayings.add(wiseSaying);
    }
}
