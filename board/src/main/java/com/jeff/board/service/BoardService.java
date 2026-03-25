package com.jeff.board.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.jeff.board.model.NoticeBoardVO;
import com.jeff.board.repository.BoardDao;
//병합1322
@Service("boardService")
public class BoardService {
	private final BoardDao boardDao;
	//123
	Logger logger = LoggerFactory.getLogger("com.jeff.board.service.BoardService");
	

//	@Autowired
	public BoardService(BoardDao boardDao) {
		super();
		this.boardDao = boardDao;
	}
	
	public List<NoticeBoardVO> listArticles() {
		List<NoticeBoardVO> articleList = boardDao.selectAllArticles();
		return articleList;
	}
	
	public void addArticle(NoticeBoardVO noticeBoard) {
		boardDao.insertArticle(noticeBoard);
	}
	
	public NoticeBoardVO viewArticle(int articleNo) {
		NoticeBoardVO article = boardDao.selectArticle(articleNo);
		logger.info("========================> 글 조회 번호: " + article.getArticle_no());
		logger.info("========================> 글 조회 번호: " + article.getTitle());
		return article;
	}
	
	public void removeArticle(int aritcleNo) {
		boardDao.deleteArticle(aritcleNo);
	}
	
	public void editArticle(NoticeBoardVO noticeBoard) {
		boardDao.updateArticle(noticeBoard);
	}
}
