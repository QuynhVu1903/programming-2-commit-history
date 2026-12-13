package part01;

import java.util.Collection;

import common.Commit;

public class CommitIds {

    public Collection<String> getCommitIds(String commitLog) {
        return Commit.parseAll(commitLog).stream()
                .map(Commit::id)
                .toList();
    }
}