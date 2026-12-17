package com.rojas.library.loans.application.service.exceptions;

import com.rojas.library.shared.exceptions.PrankException;
import lombok.Getter;

import java.util.UUID;

@Getter
public class ConflictOfInterestException extends PrankException {
    private final UUID adminId;
    public ConflictOfInterestException(UUID adminId) {
        super("You cannot audit or delete your own loans. Nice conflict of interest.");
        this.adminId = adminId;
    }

    @Override
    public UUID getAuthorId() {
        return adminId;
    }
}
