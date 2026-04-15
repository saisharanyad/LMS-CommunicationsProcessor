package com.lms.respository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.lms.entity.BookStatusCommEntity;

@Repository
public interface BookStatusCommRepository extends JpaRepository<BookStatusCommEntity,Long> {

	public static final String UPDATE_BOOK_COMM_STATUS = " update BookStatusCommEntity b set "
			+ " b.notificationStatus = 'COMM_EMAILED' , b.updated = CURRENT_TIMESTAMP ,"
			+ " b.notificationDesc = 'Wishlist Comm EMAILED' where b.bookId = :bookId and b.userId = :userId and "
			+ " b.notificationStatus= 'COMM_AWAIT'  ";
	
	@Transactional
	@Modifying
	@Query(UPDATE_BOOK_COMM_STATUS)
	void updateBookCommStatus(@Param("bookId") Long bookId,@Param("userId") Long userId);
}
