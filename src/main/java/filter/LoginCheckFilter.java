package filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
//import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

//@WebFilter("/LoginCheckFilter")
public class LoginCheckFilter extends HttpFilter implements Filter {
       
	private static final long serialVersionUID = 1L;

    public LoginCheckFilter() {
        super();
    }

	public void destroy() {
		
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest httprequset = (HttpServletRequest) request;
		HttpSession session = httprequset.getSession(false); //세션 있으면 가져오고 없으면 안만든다
		
		System.out.println("LoginCheckFilter");
		boolean login = false;
		
		// 플래그 기법
		if(session != null) {
			if (session.getAttribute("MEMBER") != null) {
				login = true;
			}
		}
		
		if (login) {
			chain.doFilter(request, response); // 정상 작동
		}else { // 로그인 하도록 하기
			RequestDispatcher disoatcher =
					request.getRequestDispatcher("/LoginForm.jsp");
			disoatcher.forward(request, response);
		}
		
	}

	
	public void init(FilterConfig fConfig) throws ServletException {
		
	}

}
