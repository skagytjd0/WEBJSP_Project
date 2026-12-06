-- t_member
create table t_member(
    id            varchar2(50)  primary key
    , password    varchar2(100) not null
    , name        varchar2(100) not null
    , mobile      varchar2(20)
    , email       varchar2(100)
    , address     varchar2(500)
    , member_role varchar2(10)  default 'USER'
    , status      varchar2(10)  default 'ACTIVE'
    , reg_date    date          default sysdate
);

-- t_item
create table t_item(
    no            number        primary key
    , name        varchar2(300) not null
    , description varchar2(4000)
    , start_price number        not null
    , status      varchar2(10)  default 'ONGOING'
    , reg_date    date          default sysdate
);

-- t_bid
create table t_bid(
    no          number       primary key
    , item_no   number       not null references t_item(no)
    , member_id varchar2(50) not null references t_member(id)
    , price     number       not null
    , bid_date  date         default sysdate
);

-- t_win
create table t_win(
    no          number       primary key
    , item_no   number       not null references t_item(no)
    , member_id varchar2(50) not null references t_member(id)
    , price     number       not null
    , paid      char(1)      default 'N'
    , win_date  date         default sysdate
);

-- t_inquiry
create table t_inquiry(
    no            number         primary key
    , member_id   varchar2(50)   not null references t_member(id)
    , title       varchar2(1000) not null
    , content     varchar2(4000) not null
    , answer      varchar2(4000)
    , status      varchar2(10)   default 'WAIT'
    , reg_date    date           default sysdate
    , answer_date date
);

create sequence seq_t_item_no nocache;
create sequence seq_t_bid_no nocache;
create sequence seq_t_win_no nocache;
create sequence seq_t_inquiry_no nocache;

insert into t_member(id, password, name, member_role)
 values('admin', 'admin', '관리자', 'ADMIN');

insert into t_member(id, password, name, mobile, email, address)
 values('hong', '1234', '홍길동', '010-1111-2222', 'hong@test.com', '서울시');
insert into t_member(id, password, name, mobile, email, address)
 values('kim', '1234', '김철수', '010-2222-3333', 'kim@test.com', '경기도 성남시');
insert into t_member(id, password, name, mobile, email, address)
 values('lee', '1234', '이영희', '010-3333-4444', 'lee@test.com', '인천시');
insert into t_member(id, password, name, mobile, email, address)
 values('park', '1234', '박민수', '010-4444-5555', 'park@test.com', '부산시');
insert into t_member(id, password, name, mobile, email, address)
 values('choi', '1234', '최수진', '010-5555-6666', 'choi@test.com', '대전시');
insert into t_member(id, password, name, mobile, email, address)
 values('jung', '1234', '정우성', '010-6666-7777', 'jung@test.com', '광주시');

insert into t_item(no, name, description, start_price)
 values(seq_t_item_no.nextval, '중고 노트북', '상태 좋은 노트북입니다', 300000);
insert into t_item(no, name, description, start_price)
 values(seq_t_item_no.nextval, '기계식 키보드', '청축 키보드입니다', 50000);
insert into t_item(no, name, description, start_price)
 values(seq_t_item_no.nextval, '무선 마우스', '저소음 무선 마우스입니다', 20000);
insert into t_item(no, name, description, start_price)
 values(seq_t_item_no.nextval, '27인치 모니터', 'QHD 해상도 모니터입니다', 150000);
insert into t_item(no, name, description, start_price)
 values(seq_t_item_no.nextval, '노이즈캔슬링 헤드폰', '박스 포함 상태 양호합니다', 120000);
insert into t_item(no, name, description, start_price)
 values(seq_t_item_no.nextval, '태블릿 PC', '펜슬 포함 판매합니다', 250000);
insert into t_item(no, name, description, start_price)
 values(seq_t_item_no.nextval, '블루투스 스피커', '휴대용 방수 스피커입니다', 40000);

insert into t_bid(no, item_no, member_id, price)
 values(seq_t_bid_no.nextval, 1, 'hong', 310000);
insert into t_bid(no, item_no, member_id, price)
 values(seq_t_bid_no.nextval, 1, 'kim', 320000);
insert into t_bid(no, item_no, member_id, price)
 values(seq_t_bid_no.nextval, 1, 'lee', 350000);

insert into t_inquiry(no, member_id, title, content)
 values(seq_t_inquiry_no.nextval, 'hong', '배송 문의드립니다', '낙찰 후 배송은 얼마나 걸리나요?');
insert into t_inquiry(no, member_id, title, content)
 values(seq_t_inquiry_no.nextval, 'kim', '입찰 취소 가능한가요?', '실수로 금액을 잘못 입력했습니다.');
insert into t_inquiry(no, member_id, title, content)
 values(seq_t_inquiry_no.nextval, 'lee', '결제 방법 안내 부탁드립니다', '계좌이체 외에 카드 결제도 되나요?');
insert into t_inquiry(no, member_id, title, content)
 values(seq_t_inquiry_no.nextval, 'park', '상품 상태 문의', '중고 노트북 배터리 수명이 궁금합니다.');
insert into t_inquiry(no, member_id, title, content)
 values(seq_t_inquiry_no.nextval, 'choi', '회원 정보 수정 관련', '이메일 주소 변경 방법을 알려주세요.');
insert into t_inquiry(no, member_id, title, content)
 values(seq_t_inquiry_no.nextval, 'hong', '낙찰 기한 문의', '낙찰 후 며칠 이내에 입금해야 하나요?');

commit;
