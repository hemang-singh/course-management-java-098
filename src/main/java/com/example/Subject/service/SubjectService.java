package com.example.Subject.service;



import com.example.Subject.model.Subject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SubjectService {

    private List<Subject> subjectList = new ArrayList<>();
    private Long nextId = 1L;

    public List<Subject> getAllSubjects() {
        return subjectList;
    }

    public Subject addSubject(Subject subject) {
        subject.setId(nextId++);
        subjectList.add(subject);
        return subject;
    }

    public Subject updateSubject(Long id, Subject subject) {
        for (Subject s : subjectList) {
            if (s.getId().equals(id)) {
                s.setSubjectCode(subject.getSubjectCode());
                s.setSubjectName(subject.getSubjectName());
                return s;
            }
        }
        return null;
    }

    public void deleteSubject(Long id) {
        subjectList.removeIf(s -> s.getId().equals(id));
    }
}

