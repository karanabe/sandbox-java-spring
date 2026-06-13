package io.github.karanabe;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public final class HistoryService {

    private final List<HistoryEntry> entries = new ArrayList<>();

    public synchronized void record(String command, String result) {
        entries.add(new HistoryEntry(command, result));
    }

    public synchronized List<HistoryEntry> snapshot() {
        return List.copyOf(entries);
    }
}
