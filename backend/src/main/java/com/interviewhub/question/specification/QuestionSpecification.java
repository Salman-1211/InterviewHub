package com.interviewhub.question.specification;

import com.interviewhub.common.enums.Difficulty;
import com.interviewhub.common.enums.Platform;
import com.interviewhub.common.enums.QuestionType;
import com.interviewhub.question.entity.Question;
import org.springframework.data.jpa.domain.Specification;

public class QuestionSpecification {
    public static Specification<Question> hasTitle(String search) {

        return (root, query, cb) -> {

            if (search == null || search.isBlank()) {
                return cb.conjunction();
            }

            return cb.like(
                    cb.lower(root.get("title")),
                    "%" + search.toLowerCase() + "%"
            );
        };
    }

    public static Specification<Question> hasDifficulty(Difficulty difficulty) {

        return (root, query, cb) -> {

            if (difficulty == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("difficulty"), difficulty);
        };
    }

    public static Specification<Question> hasQuestionType(QuestionType questionType) {

        return (root, query, cb) -> {

            if (questionType == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("questionType"), questionType);
        };
    }

    public static Specification<Question> hasPlatform(Platform platform) {

        return (root, query, cb) -> {

            if (platform == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("platform"), platform);
        };
    }
}
