@FunctionalInterface
interface ShareAction {
    void share(ShareFile file);
}

class ShareFile {
    String name;

    ShareFile(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

public class ShareButton {
    static void main() {
        ShareFile photos = new ShareFile("vacation.png");

        ShareAction instagram = (file) -> {
            System.out.println("Posting " + file.getName() + " to instagram");
        };
        ShareAction whatsApp = (file) -> {
            System.out.println("Posting " + file.getName() + " to whatsapp");
            // notification
        };
        ShareAction mail = (file) -> {
            System.out.println("Send " + file.getName() + " to email");
        };

        shareOnSmartphone(photos, instagram);
        shareOnSmartphone(photos, whatsApp);
        shareOnSmartphone(photos, mail);
    }

    static void shareOnSmartphone(ShareFile file, ShareAction action) {
        System.out.println("Tapped on the share button");
        action.share(file);
    }
}
