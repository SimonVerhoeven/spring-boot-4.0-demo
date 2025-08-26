package dev.simonverhoeven.springboot4demo;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class JSpecifiedService {

    public @NonNull List<String> getBorrowedBooks(@Nullable Long loanerId) {
        if (loanerId == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList("Some book");
    }
}
