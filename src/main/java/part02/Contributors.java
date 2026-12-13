package part02;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

import common.Commit;

public class Contributors {

    public Collection<String> getContributors(String commitLog) {
        return Commit.parseAll(commitLog).stream()
                .map(Commit::author)
                .collect(Collectors.toSet());
    }

    public Map<String, Collection<String>> groupCommitIdsByContributors(String commitLog) {
        return Commit.parseAll(commitLog).stream()
                .collect(Collectors.groupingBy(
                        Commit::author,
                        Collectors.mapping(Commit::id, Collectors.toCollection(ArrayList::new))));
    }
}