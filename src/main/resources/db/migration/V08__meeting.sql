CREATE TABLE meeting (
                          id BIGSERIAL PRIMARY KEY,

                          meeting_date DATE,

                          meeting_time TIME,

                          location VARCHAR(255),

                          agenda TEXT,

                          minutes TEXT,

                          created_by BIGINT,
                          updated_at timestamp  ,
                          deleted_at  timestamp  ,
                          created_at  timestamp ,
                          is_active  CHAR(1) ,
                          status   CHAR(1),

                          CONSTRAINT fk_meetings_created_by
                              FOREIGN KEY (created_by)
                                  REFERENCES members(id)
);