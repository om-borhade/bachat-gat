CREATE TABLE savings (
                         id BIGSERIAL PRIMARY KEY,
                         member_id BIGINT NOT NULL,
                         amount DECIMAL(15,2) NOT NULL,
                         saving_month timestamp ,
                         payment_date timestamp ,
                         payment_reference VARCHAR(255),
                         updated_at timestamp ,
                         deleted_at  timestamp  ,
                         created_at  timestamp  ,
                         is_active  CHAR(1) ,
                         status   CHAR(1),

                         CONSTRAINT fk_savings_member
                             FOREIGN KEY (member_id)
                                 REFERENCES members(id)
);