package com.codingshuttle.jpaTutorial.jpaTuts.dto;

import com.codingshuttle.jpaTutorial.jpaTuts.entities.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStates {
    private final BloodGroupType bloodGroupType;
    private final Long count;
}
