package patterns;

import application.Application;
import application.ApplicantType;

/** FACTORY pattern: makes an applicant of a given type without the engine knowing how. */
public interface ApplicantFactory {
    Application create(ApplicantType type);
}
