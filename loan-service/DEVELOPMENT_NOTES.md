# Development Notes

## Architecture

The project follows a layered architecture:

- Controller Layer
- Service Layer
- Domain Models
- DTO Layer
- Utility Layer
- Exception Handling Layer

---

## Key Design Decisions

### BigDecimal for Financial Calculations
Used BigDecimal instead of double to ensure precision in EMI and financial computations.

### Validation
Used Jakarta Validation annotations for request validation.

### Risk Classification
Risk is classified based on applicant credit score:
- LOW
- MEDIUM
- HIGH

### Eligibility Checks
Applications are rejected for:
- Low credit score
- Age + tenure exceeding limit
- EMI exceeding allowed income threshold

### Error Handling
Implemented centralized exception handling using `@RestControllerAdvice`.

---

## Assumptions

- Base interest rate starts at 12%
- Additional premiums are applied based on:
    - Risk band
    - Employment type
    - Loan size

- Loan offer generated only if applicant passes eligibility criteria.

---

## Future Enhancements

- Database persistence
- API documentation using Swagger
- Unit tests
- CI/CD pipeline
- Dockerization