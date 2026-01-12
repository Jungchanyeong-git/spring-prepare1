package com.meta.springprepare.memo;

import lombok.*;

import java.util.Date;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor

public class Memo {
    private final String username; //final이 들어가면 필수적이게 됨
    private final String title;
    private String contents;
    private Date createAt;
    private Date updatedAt;

    public void writeMemo(){
    }
}