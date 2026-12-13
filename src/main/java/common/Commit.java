package common;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public record Commit(String id, String author, String parentId, String text) {

    private static final Pattern HEADER = Pattern.compile(
            "^Commit ([A-Za-z0-9]+) by (.+?) \\(Parent: ([A-Za-z0-9]+)\\)[ \\t]*$",
            Pattern.MULTILINE);

    public static List<Commit> parseAll(String log) {
        String content = log.replace("\r\n", "\n");
        List<MatchResult> headers = HEADER.matcher(content).results().toList();
        List<Commit> commits = new ArrayList<>();

        for (int i = 0; i < headers.size(); i++) {
            MatchResult header = headers.get(i);
            int end = i + 1 < headers.size() ? headers.get(i + 1).start() : content.length();
            String text = content.substring(header.start(), end).stripTrailing();
            commits.add(new Commit(header.group(1), header.group(2), header.group(3), text));
        }
        return commits;
    }
}